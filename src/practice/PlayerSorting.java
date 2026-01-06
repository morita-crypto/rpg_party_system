package practice;

import java.util.ArrayList;

/**
 * プレイヤーソートクラス
 * 
 *  このクラスの目的
 * → ArrayListのソート処理を学ぶ
 * 　（バブルソートでレベル順に並び替え）
 * 
 *  学習ポイント
 * → バブルソートアルゴリズムの理解
 * → 二重ループの使い方
 * → ArrayList.get()とset()での要素交換
 * → モダンなJavaの書き方（ラムダ式）
 * 
 * @author JavaQuest
 * @version 1.0
 */
public class PlayerSorting {
	
	/**
	 * メインメソッド - プレイヤーのレベル順ソートを実演
	 * 
	 * 実演内容:
	 * 1. プレイヤーリストの作成
	 * 2. バブルソートでレベル順に並び替え
	 * 3. ランキング形式で結果表示
	 * 
	 * @param args コマンドライン引数（使用しない）
	 */
	public static void main(String[] args) {
		// 1. プレイヤーリストを作成
		ArrayList<SortablePlayer> players = new ArrayList<>();

		// 2. プレイヤーを追加
		players.add(new SortablePlayer("勇者", 15));
		players.add(new SortablePlayer("戦士", 12));
		players.add(new SortablePlayer("魔法使い", 18));
		players.add(new SortablePlayer("僧侶", 10));
		players.add(new SortablePlayer("盗賊", 14));

		System.out.println("=== ソート前 ===");
		for (SortablePlayer p : players) {
			System.out.println(p);
		}

		// 3. レベルの高い順でソート（バブルソート）
		// 高校生にも分かりやすい方法でソートします
		System.out.println("🔄 ソート中...");

		// 外側のループ: 何度も繰り返して並び替える
		for (int i = 0; i < players.size() - 1; i++) {
			// 内側のループ: 隣同士を比較して交換
			for (int j = 0; j < players.size() - 1 - i; j++) {
				// 左側のプレイヤーのレベルが低い場合、交換する
				if (players.get(j).getLevel() < players.get(j + 1).getLevel()) {
					// 2つの要素を交換（バブルソートの基本操作）
					SortablePlayer temp = players.get(j);     // 一時保存
					players.set(j, players.get(j + 1));       // 右を左に
					players.set(j + 1, temp);                 // 左を右に
				}
			}
		}

		// 🔥 ボーナス: モダンなJavaの書き方（参考）
		// 上記のバブルソートの代わりに、1行で書けます！
		// players.sort((a, b) -> b.getLevel() - a.getLevel());

		// 4. ソート結果を表示
		System.out.println("\n=== レベル順ランキング ===");
		for (int i = 0; i < players.size(); i++) {
			String medal = "";
			if (i == 0) medal = "🥇";      // 1位は金メダル
			else if (i == 1) medal = "🥈"; // 2位は銀メダル
			else if (i == 2) medal = "🥉"; // 3位は銅メダル
			else medal = "  ";             // 4位以下は空白

			System.out.println(medal + " " + (i + 1) + "位: " + players.get(i));
		}
	}
}
