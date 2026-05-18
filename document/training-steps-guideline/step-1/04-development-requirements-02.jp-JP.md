# 📘 開発要件：第2章 - API概要

以下は、API が提供する機能をまとめた一覧表です。

- **API の役割（ビジネス的な意味）**
- **HTTP メソッド & エンドポイント**

## 🧩 API 全体サマリーテーブル

| カテゴリ                     | API                      | Method & Endpoint                                          | 説明（簡易）                                                   |
| ---------------------------- | ------------------------- | ----------------------------------------------------------- | -------------------------------------------------------------- |
| **User API**                 | エンドクライアント取得   | `GET /v4/user/Recruiter?recruiterId=`                       | エンドクライアントのプロフィール（企業情報）を取得。            |
|                              | インフルエンサー取得      | `GET /v4/user/Jobseeker?jobseekerId=`                     | インフルエンサーのプロフィール（名前・SNS・フォロワー数）。      |
| **Recruiter Project API**    | プロジェクト作成          | `POST /v4/recruiter/project/RecruiterProject`               | 新規プロジェクト作成（初期ステータスは **open**）。             |
|                              | プロジェクト検索          | `GET /v4/recruiter/project/RecruiterProjects`               | エンドクライアントが所有するプロジェクト一覧を取得。            |
|                              | プロジェクト取得          | `GET /v4/recruiter/project/RecruiterProject?projectId=`     | プロジェクトの詳細情報を取得。                                 |
|                              | プロジェクト更新          | `PUT /v4/recruiter/project/RecruiterProject`                | タイトル／説明／要件の編集（**open** のときのみ）。             |
|                              | プロジェクト開始          | `PUT /v4/recruiter/project/RecruiterProject/start`          | **accepted** が存在すると **in_progress** へ移行。              |
|                              | プロジェクトキャンセル     | `PUT /v4/recruiter/project/RecruiterProject/cancel`         | accepted が 0 件のときキャンセル可能。                          |
|                              | 応募一覧閲覧              | `GET /v4/recruiter/project/ProjectApplications`             | プロジェクトに対するインフルエンサー応募一覧を取得。            |
|                              | 応募承認                  | `PUT /v4/recruiter/project/ProjectApplication/accept`       | 応募を **accepted** に変更（最終決定）。                       |
|                              | 応募却下                  | `PUT /v4/recruiter/project/ProjectApplication/reject`       | 応募を **rejected** に変更（最終決定）。                       |
| **Jobseeker Project API**   | プロジェクト検索          | `GET /v4/jobseeker/project/JobseekerProjects`             | インフルエンサーが閲覧できるプロジェクト一覧（主に **open**）。 |
|                              | プロジェクト取得          | `GET /v4/jobseeker/project/JobseekerProject?projectId=`   | プロジェクト詳細（タイトル・要件・ステータス）を閲覧。         |
|                              | 自分の応募一覧            | `GET /v4/jobseeker/project/JobseekerProjectApplications`  | インフルエンサーが提出した応募一覧を取得。                      |
|                              | プロジェクト応募          | `POST /v4/jobseeker/project/JobseekerProjectApplication`  | 応募メッセージを送信（1 プロジェクト 1 回のみ）。               |
