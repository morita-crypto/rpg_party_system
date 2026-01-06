# 🎮 RPGパーティシステム

高校生でもわかる！JavaでRPGのパーティ管理システムを作ろう

## 📖 このプロジェクトって何？

RPGゲーム（ドラクエやポケモンみたいな）で使う**パーティ管理システム**です。

- 👥 **パーティメンバー管理**：仲間を追加・削除・検索
- 🎒 **インベントリ管理**：アイテムの入手・使用・管理
- 📊 **ArrayList学習**：Javaの重要なデータ構造を実践で学ぶ

## 🏗️ アプリケーション構成図

```
rpg_party_system/
├── src/
│   ├── com/javaquest/
│   │   ├── 🎮 RPGSystem.java (メイン実行クラス)
│   │   │   ├── ArrayList基本操作デモ
│   │   │   ├── パーティ管理デモ
│   │   │   └── インベントリデモ
│   │   │
│   │   ├── manager/
│   │   │   └── 👥 PartyManager.java (パーティ管理)
│   │   │       ├── メンバー追加/削除
│   │   │       ├── メンバー検索
│   │   │       ├── レベルアップ
│   │   │       └── 統計表示
│   │   │
│   │   └── model/
│   │       ├── 🧙♂️ Player.java (プレイヤー情報)
│   │       │   ├── 名前、HP、レベル、職業
│   │       │   ├── 回復/ダメージ処理
│   │       │   └── レベルアップ処理
│   │       │
│   │       └── 🎒 Inventory.java (アイテム管理)
│   │           ├── アイテム追加/使用
│   │           ├── 在庫管理
│   │           └── インベントリ表示
│   │
│   └── practice/
│       ├── 📝 Practice01.java (ArrayList基本練習)
│       ├── 🔄 PlayerSorting.java (プレイヤーソート)
│       ├── ⚡ SortablePlayer.java (ソート可能プレイヤー)
│       └── 📦 ItemManager.java (アイテム管理練習)
│
└── 📖 README.md (このファイル)
```

## 🚀 実行方法

### 1. 必要なもの
- Java 8以上
- IDE（Eclipse、IntelliJ、VS Codeなど）

### 2. 実行手順
```bash
# プロジェクトをクローン
git clone <このリポジトリのURL>

# メインクラスを実行
java -cp src com.javaquest.RPGSystem
```

### 3. 実行結果例
```
=== ArrayList 基本操作 ===

アイテムリスト: [ポーション, エリクサー, フェニックスの尾]
最初のアイテム: ポーション
削除後: [ポーション, フェニックスの尾]

全アイテム:
  - ポーション
  - フェニックスの尾

=== パーティ管理 ===

✅ 勇者アレン が加わった！
✅ 戦士ベルン が加わった！
✅ 魔法使いクレア が加わった！
✅ 僧侶ダイアン が加わった！

=== パーティメンバー ===
  [1] 勇者アレン [勇者] Lv.5 HP:150
  [2] 戦士ベルン [戦士] Lv.8 HP:180
  [3] 魔法使いクレア [魔法使い] Lv.3 HP:100
  [4] 僧侶ダイアン [僧侶] Lv.4 HP:120
```

## 📚 ArrayListって何？なぜ使うの？

### 🤔 配列との違い

| 項目 | 配列 | ArrayList |
|------|------|-----------|
| **サイズ** | 固定（変更不可） | 可変（自由に増減） |
| **宣言** | `String[] items = new String[5];` | `List<String> items = new ArrayList<>();` |
| **追加** | できない | `items.add("新アイテム");` |
| **削除** | できない | `items.remove("アイテム");` |

### 💡 身近な例で理解しよう

**配列 = 決まった席数の教室**
- 30人クラスなら30席固定
- 転校生が来ても席を増やせない

**ArrayList = 伸縮自在な会議室**
- 人数に合わせて席を増減
- 必要な分だけ用意できる

### 🔧 ArrayList基本操作

```java
// 1. 作成
List<String> items = new ArrayList<>();

// 2. 追加
items.add("ポーション");        // [ポーション]
items.add("エリクサー");        // [ポーション, エリクサー]

// 3. 取得
String first = items.get(0);    // "ポーション"

// 4. 削除
items.remove("ポーション");     // [エリクサー]

// 5. 検索
boolean hasItem = items.contains("エリクサー"); // true

// 6. サイズ
int size = items.size();        // 1

// 7. 全部表示
for (String item : items) {
    System.out.println(item);
}
```

## 🛠️ トラブルシューティング

### ❌ よくあるエラーと解決法

#### 1. `IndexOutOfBoundsException`
```java
// ❌ ダメな例
List<String> items = new ArrayList<>();
String item = items.get(0); // エラー！まだ何も入ってない

// ✅ 正しい例
List<String> items = new ArrayList<>();
items.add("ポーション");
String item = items.get(0); // OK！
```

#### 2. `NullPointerException`
```java
// ❌ ダメな例
List<String> items = null;
items.add("ポーション"); // エラー！

// ✅ 正しい例
List<String> items = new ArrayList<>();
items.add("ポーション"); // OK！
```

#### 3. `ConcurrentModificationException`
```java
// ❌ ダメな例（ループ中に削除）
for (String item : items) {
    if (item.equals("ポーション")) {
        items.remove(item); // エラー！
    }
}

// ✅ 正しい例
items.removeIf(item -> item.equals("ポーション"));
```

### 🔍 デバッグのコツ

1. **System.out.println()で確認**
```java
System.out.println("現在のアイテム数: " + items.size());
System.out.println("アイテム一覧: " + items);
```

2. **isEmpty()で空チェック**
```java
if (items.isEmpty()) {
    System.out.println("アイテムがありません");
    return;
}
```

3. **try-catch で安全に**
```java
try {
    String item = items.get(index);
} catch (IndexOutOfBoundsException e) {
    System.out.println("インデックスが範囲外です");
}
```

## 📁 ファイル構成

```
src/
├── com/javaquest/
│   ├── RPGSystem.java          # メイン実行クラス
│   ├── manager/
│   │   └── PartyManager.java   # パーティ管理
│   └── model/
│       ├── Player.java         # プレイヤー情報
│       └── Inventory.java      # インベントリ管理
└── practice/
    ├── Practice01.java         # ArrayList基本練習
    ├── PlayerSorting.java      # プレイヤーソート
    ├── SortablePlayer.java     # ソート可能プレイヤー
    └── ItemManager.java        # アイテム管理練習
```

## 🎯 学習ポイント

### 初心者向け
- [ ] ArrayListの基本操作（追加、削除、取得）
- [ ] for-each文でのループ処理
- [ ] オブジェクト指向の基本（クラス、メソッド）

### 中級者向け
- [ ] コレクションフレームワークの理解
- [ ] HashMap vs ArrayList の使い分け
- [ ] 例外処理の実装

### 上級者向け
- [ ] ジェネリクスの活用
- [ ] ラムダ式とStream API
- [ ] デザインパターンの適用

## 🤝 貢献方法

1. このリポジトリをフォーク
2. 新しいブランチを作成 (`git checkout -b feature/新機能`)
3. 変更をコミット (`git commit -am '新機能を追加'`)
4. ブランチにプッシュ (`git push origin feature/新機能`)
5. プルリクエストを作成

## 📝 ライセンス

このプロジェクトはMITライセンスの下で公開されています。

## 🙋♂️ 質問・サポート

- **バグ報告**: Issuesタブで報告してください
- **質問**: Discussionsで気軽に質問してください
- **改善提案**: プルリクエストをお待ちしています！

---

**🎮 楽しくJavaを学ぼう！**

このプロジェクトを通じて、ArrayListの使い方とオブジェクト指向プログラミングの基礎を身につけましょう。