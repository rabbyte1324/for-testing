# 開発要件: 第3章 - DDL定義

---

## 説明

- このステップでは、データベースに必要なDDLを定義する必要があります。
- 以下は、DDL定義テンプレートのサンプルです

## データベーステーブル

### プロジェクトワークテーブル

```sql
USE mini_jobmatch;

-- プロジェクトワークテーブル
CREATE TABLE table_name
(
    -- テーブルのカラムをここに記述します
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;
```
