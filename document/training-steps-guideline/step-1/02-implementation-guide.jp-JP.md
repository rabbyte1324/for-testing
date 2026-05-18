# 📘 実装ガイド

## ステップ1 トレーニング開始前に行うこと

- 以下の API 開発ガイドラインを確認してください：  
  https://github.com/plan-b-co-jp/sd-development-guideline/tree/main/pages/backend/chapters
- リポジトリ **cm-training-backend-api-intern** をクローンしてください：  
  https://github.com/plan-b-co-jp/cm-training-backend-api-intern
- ローカル開発環境に MySQL をセットアップし、データベースマイグレーションを実行してください。
  - migrations フォルダー内の [Migration Guide](../../../migration/README.md)を読み、手順に従ってください。
- **main** ブランチからチェックアウトし、自分用のトレーニングブランチを作成してください（例：`{your_name}_training_backend/main`）。  
- Ticket Template から自分用のチケットを複製してください。PBI チケットをコピーすると、関連する DBI 子チケットも自動的にコピーされます。  
- その後、テンプレート名を自分の名前に変更してください。DBI 子チケットも同様にリネームします。  
- 例：**[PBI]【Template】Backend Training → [PBI]【Yourname】Backend Training**  
- PBI テンプレートチケット： https://happy.plan-b.love/issues/33554

## チケットの実装を始める前に

- 自分のトレーニングブランチからチェックアウトし、**「DBI/xxxxx」** 形式で新しいブランチを作成してください。  
  - *xxxxx* はチケット番号です。例：**DBI/33555**

## チケットの実装が完了したら

- 自分のトレーニングブランチへ向けて Pull Request を作成してください。  
- PR のラベルを **DBI** に設定してください。  
- PR 説明欄はテンプレートに従って記入してください。Test Result セクションには以下を必ず含めてください：  
  - Postman で API を実行したスクリーンショット（Status code: 200, 400, 404）  
  - ローカル環境でユニットテストが成功したスクリーンショット  
- 例： https://github.com/plan-b-co-jp/cm-training-backend-api-intern/pull/57  
- Copilot にレビューを依頼し、指摘があれば修正してください。

## サンプル API

- キャッチアップ用として、v4 テンプレートを使用して実装済みの API が 3 つ用意されています：
  - Recruiter 側から新しい Project を作成する API（POST）  
    - Controller クラス名：RecruiterProjectController  
    - Function クラス名：createRecruiterProject  
  - Recruiter 側から Project 一覧を検索する API（GET）  
    - Controller クラス名：RecruiterProjectController  
    - Function クラス名：searchRecruiterProjects  
  - Recruiter 側から Project 詳細を更新する API（PUT）  
    - Controller クラス名：RecruiterProjectController  
    - Function クラス名：updateRecruiterProject  

- [サンプル API Controller パス](../../../apps/recruiter-project-api/src/main/java/com/training/intern/minijobmatch/recruiter/project/api/adapter/v4/controller/project/RecruiterProjectController.java)
