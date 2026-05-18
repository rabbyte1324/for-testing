# Mini Job Match API トレーニング

[日本語](#japanese) | [English](./README.en.md)

---

## Japanese

### 概要

このリポジトリは、TypeSpecを使用してMini Job Match APIを開発するためのトレーニング用プロジェクトです。

### 前提条件

- Node.js 22.14.0
- pnpm 10.13.1
- Docker
- Volta (推奨)

### プロジェクト構造

```
backend-api-training-intern/
├── README.md                # プロジェクト説明
├── .gitignore              # Git除外設定
└── document/               # ドキュメントディレクトリ
    └── swagger/            # Swaggerトレーニング
        ├── README.md       # このファイル
        ├── package.json    # ルートパッケージ設定
        ├── pnpm-workspace.yaml # pnpmワークスペース設定
        ├── turbo.json      # Turbo設定
        ├── user-api/ # Mini JobMatch!/User API
        │   ├── main.tsp
        │   ├── package.json
        │   ├── tspconfig.yaml
        │   ├── docker-compose.yaml
        │   └── tsp-output/
        ├── recruiter-project-api/ # Mini JobMatch!/Recruiter Project API
        │   ├── main.tsp
        │   ├── package.json
        │   ├── tspconfig.yaml
        │   ├── docker-compose.yaml
        │   └── tsp-output/
        └── jobseeker-project-api/ # Mini JobMatch!/Jobseeker Project API
            ├── main.tsp
            ├── package.json
            ├── tspconfig.yaml
            ├── docker-compose.yaml
            └── tsp-output/
```

### セットアップ

1. **依存関係のインストール**
   ```bash
   pnpm install
   ```

2. **Node.jsバージョンの設定**
   ```bash
   volta pin node@22.14.0
   ```

### 開発コマンド

#### ビルド
```bash
# 全APIをビルド
volta run --node 22.14.0 pnpm build

# 特定のAPIのみビルド
volta run --node 22.14.0 pnpm build:user-api
volta run --node 22.14.0 pnpm build:recruiter-project-api  
volta run --node 22.14.0 pnpm build:jobseeker-project-api
```

#### 開発モード（ファイル監視）
```bash
# 全APIを監視モードで起動
volta run --node 22.14.0 pnpm watch

# 特定のAPIのみ監視モード
volta run --node 22.14.0 pnpm watch:user-api
volta run --node 22.14.0 pnpm watch:recruiter-project-api
volta run --node 22.14.0 pnpm watch:jobseeker-project-api
```

#### 全APIのSwaggerUI・Mockサーバーを一括起動

**3つすべてのAPIサービスを起動:**
```bash
# User API (ポート20001/21001)
cd user-api && docker-compose up -d && cd ..

# Recruiter Project API (ポート20002/21002)  
cd recruiter-project-api && docker-compose up -d && cd ..

# Jobseeker Project API (ポート20003/21003)
cd jobseeker-project-api && docker-compose up -d && cd ..
```

**一行で全て起動:**
```bash
(cd user-api && docker-compose up -d) && (cd recruiter-project-api && docker-compose up -d) && (cd jobseeker-project-api && docker-compose up -d)
```

**サービス確認:**
```bash
docker ps | grep -E "(swagger-ui|mock-server)"
```

**全サービス停止:**
```bash
(cd user-api && docker-compose down) && (cd recruiter-project-api && docker-compose down) && (cd jobseeker-project-api && docker-compose down)
```

### アクセス先

#### User API
- **SwaggerUI**: http://localhost:20001
- **Mockサーバー**: http://localhost:21001

#### Recruiter Project API  
- **SwaggerUI**: http://localhost:20002
- **Mockサーバー**: http://localhost:21002

#### Jobseeker Project API
- **SwaggerUI**: http://localhost:20003
- **Mockサーバー**: http://localhost:21003

### API テスト例

```bash
# User API Mockサーバーでヘルスチェック
curl http://localhost:21001/health

# Recruiter Project API Mockサーバーでヘルスチェック
curl http://localhost:21002/health

# Jobseeker Project API Mockサーバーでヘルスチェック
curl http://localhost:21003/health

# レスポンス例（全API共通）
{
  "status": "ok",
  "timestamp": "2025-01-31T02:54:05.000Z"
}
```

### TypeSpec ファイルの編集

1. 各APIのmain.tspファイルを編集:
   - `user-api/main.tsp`
   - `recruiter-project-api/main.tsp`  
   - `jobseeker-project-api/main.tsp`
2. 自動的に再コンパイルされる（watchモード時）
3. 対応するSwaggerUIとMockサーバーが自動更新される

### ポート設定

| API | SwaggerUI | Mockサーバー |
|-----|-----------|-------------|
| User API | 20001 | 21001 |
| Recruiter Project API | 20002 | 21002 |
| Jobseeker Project API | 20003 | 21003 |

### 開発ワークフロー

1. TypeSpecファイル（`.tsp`）を編集
2. 自動コンパイルでOpenAPI仕様が生成される
3. SwaggerUIで仕様を確認
4. MockサーバーでAPIをテスト
5. 必要に応じて仕様を調整

