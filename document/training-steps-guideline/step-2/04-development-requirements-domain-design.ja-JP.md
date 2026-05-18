# 4. 開発要件 - データ構造設計

*注意: データ構造を分かりやすくするために、以下のデータモデルはTypeScript風の型定義で書かれています。しかし、実際のバックエンド開発では、これらの型をJavaのクラス、enum(列挙型)、オブジェクトに変換してください。*

*また、以下に示すドメイン設計は正確な最終版ではないことに注意してください。プロジェクトのDDD(ドメイン駆動設計)の構造に合うように調整する必要があります。*

---

## 4.1 ProjectNominationBase (招待の基本情報)

招待の核となる詳細情報を保持します。

```typescript
type ProjectNominationBase = {
  content: string,
  incentive: number
}
```

## 4.2 ProjectNomination (招待の完全な記録)

すべての詳細と追跡情報を含む、完全な招待レコードです。

```typescript
type ProjectNomination = {
  projectNominationId: 'UUID',
  projectId: 'UUID',
  projectNomination: ProjectNominationBase,
  status: 'invited' | 'accepted' | 'rejected',
  createdAt: datetime,
  updatedAt: datetime
}
```

## 4.3 RecruiterProject (企業から見たプロジェクト)

企業が自分のプロジェクトを、招待したすべてのインフルエンサーとともに見る時の構造です。

```typescript
type RecruiterProject = {
  recruiter: Recruiter,
  project: Project,
  projectNominations: ProjectNomination[]
}
```

## 4.4 JobseekerProject (インフルエンサーから見たプロジェクト)

インフルエンサーが招待されたプロジェクトを見る時の構造です。

```typescript
type JobseekerProject = {
  jobseeker: Jobseeker,
  project: Project,
  projectNomination: ProjectNomination
}
```
