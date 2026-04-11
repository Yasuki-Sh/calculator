# calculator

シンプルな四則演算を行うAndroidアプリです。

## 使用技術
- Kotlin
- Jetpack Compose
- MVVM
- StateFlow

## アーキテクチャ
`domain`と`ui`でパッケージを分離し、責務を明確に分けた構成にしています。
- `domain` : 計算ロジック（Calculator、Arithmetic）
- `ui` : 画面表示・状態管理（ViewModel、UiState）

## 工夫した点
- 計算結果をResult<BigDecimal>で扱い、エラーを型で表現
- UIはStateFlowをcollectAsState()で観察し、表示ロジックに関与しない
- ユニットテストで計算ロジックの正確性を検証


<img width="270" height="600" alt="image" src="https://github.com/user-attachments/assets/d270d7c5-62a9-4c24-b751-e60757ec7b07" />
<img width="270" height="600" alt="image" src="https://github.com/user-attachments/assets/74835d3f-f065-461d-8671-206e0f4dd473" />
