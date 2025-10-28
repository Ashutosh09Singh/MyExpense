# Export Functionality Documentation

This document describes the export functionality. MyExpense supports three export formats: **Compact CSV**, **Raw CSV**, and **JSON**.

By default the app selects **Compact CSV**, which consolidates multiple tables into a single file for convenient single-file analysis.

## Considerations

- Choose the export format that best fits your workflow and tools:
  - **Raw CSV** preserves table separation and is useful for direct database imports or when working with large datasets.
  - **Compact CSV** produces a denormalized, single-file view that is convenient for spreadsheets and quick analysis.
  - **JSON** produces a single-file denormalized representation suitable for programmatic consumption.

## Export Formats

### 1. Compact CSV

The Compact CSV export combines all relevant data into a single CSV file.

#### File produced

- `myexpense-export.csv` — contains data merged from all tables.

#### Format details

- Fields are separated by a semicolon `;`.
- Transactions are grouped by `transactionId`.
- The file starts with a header row followed by rows for each (transaction,item) pair.

Example `myexpense-export.csv`:


```
transactionId;transactionDate;transactionTotalPrice;shop;product;variant;variantGlobal;category;producer;price;quantity;transactionNote
1;1639353600000;75.57;null;Monster;568 ml;false;Energy Drink;null;4.5;1;null
1;1639353600000;75.57;null;Paper;16 Rolls;false;Utility;null;12;1;null
2;1644451200000;29.11;Aldi;Tomato;null;false;Vegetables;null;16;0.253;null
3;1644451200000;129.37;Allegro;null;null;false;null;null;null;null;Some allegro purchase
```

### 2. Raw CSV

The Raw CSV export is a literal database dump, with each table exported to a separate CSV file.

#### File Structure:

- `myexpense-export-category.csv` — ProductCategory table
- `myexpense-export-item.csv` — Item table
- `myexpense-export-producer.csv` — ProductProducer table
- `myexpense-export-product.csv` — Product table
- `myexpense-export-shop.csv` — Shop table
- `myexpense-export-transaction.csv` — TransactionBasket table
- `myexpense-export-variant.csv` — ProductVariant table

#### Tables and Their Relationships

##### 1. Category

- Primary Key: `id`
- Relationships:
  - One-to-Many with Product (categoryId)

##### 2. Item

- Primary Key: `id`
- Foreign Keys:
  - `transactionBasketId` references TransactionBasket.id
  - `productId` references Product.id
  - `variantId` references Variant.id (nullable)
- Relationships:
  - Many-to-One with Product
  - Many-to-One with Variant (optional)
  - One-to-Many with Transaction

##### 3. Producer

- Primary Key: `id`
- Relationships:
  - One-to-Many with Product (producerId)

##### 4. Product

- Primary Key: `id`
- Foreign Keys:
  - `categoryId` references Category.id
  - `producerId` references Producer.id (nullable)
- Relationships:
  - Many-to-One with Category
  - Many-to-One with Producer (optional)
  - One-to-Many with Item
  - One-to-Many with Variant

##### 5. Shop

- Primary Key: `id`
- Relationships:
  - One-to-Many with Transaction (shopId)

##### 6. Transaction

- Primary Key: `id`
- Foreign Key:
  - `shopId` references Shop.id (nullable)
- Relationships:
  - Many-to-One with Shop (optional)
  - Many-to-One with Item

##### 7. Variant

- Primary Key: `id`
- Foreign Key:
  - `productId` references Product.id
- Relationships:
  - Many-to-One with Product
  - One-to-Many with Item

#### Notes on Relationships

1. Products are categorized (Category) and may have a producer (Producer).
2. Items represent specific instances of products, potentially with variants.
3. Variants are specific versions or types of products.
4. Transactions occur at shops and consist of multiple items.

#### Data Format:

Each CSV file includes a header row followed by data rows.
The separator used in the format is the semicolon `;`

Example `myexpense-export-category.csv`:

```
id;name
0;Energy Drink
1;Utility
2;Vegetables
```


Example `myexpense-export-item.csv`:


```
id;transactionBasketId;productId;variantId;quantity;price
0;0;0;0;1;4.5
1;0;1;1;1;12
2;1;2;null;0.253;16
```


Example `myexpense-export-product.csv`:


```
id;name
```


Example `myexpense-export-shop.csv`:


```
id;categoryId;producerId;name
0;0;null;Monster
1;1;null;Paper
2;2;null;Tomato
```

Example `arru-export-shop.csv`:

```
id;name
3;Aldi
5;Allegro
```


Example `myexpense-export-transaction.csv`:


```
id;date;shopId;totalCost;note
0;1639353600000;null;75.57;null
2;1644451200000;3;29.11;null
7;1644451200000;5;129.37;Some allegro purchase
```


Example `myexpense-export-variant.csv`:


```
id;productId;name
0;0;568 ml
1;1;16 Rolls
2;null;A global variant
```

### 3. JSON

The JSON export combines all data into a single JSON file.

#### File Structure:

`myexpense-export.json` — contains transactions with nested items, product, category, variant, and producer data.

#### Data Format:

Example `myexpense-export.json`:

```json
[
  {
    "id": 0,
    "date": 1639353600000,
    "cost": 72.57,
    "note": null,
    "shop": null,
    "items": [
      {
        "id": 0,
        "price": 4.5,
        "quantity": 1.0,
        "product": {
          "id": 0,
          "name": "Monster",
          "category": {
            "id": 0,
            "name": "Energy Drink"
          },
          "producer": null
        },
        "variant": {
          "id": 0,
          "name": "568 ml",
          "global": false
        }
      },
      {
        "id": 0,
        "price": 12.0,
        "quantity": 1.0,
        "product": {
          "id": 1,
          "name": "Paper",
          "category": {
            "id": 1,
            "name": "Utility"
          },
          "producer": null
        },
        "variant": {
          "id": 1,
          "name": "16 Rolls",
          "global": false
        }
      }
    ]
  }
]
```
