package practice;

/**
 * ソート可能プレイヤークラス
 * 
 *  このクラスの目的
 * → ソート練習用のシンプルなPlayerクラス
 * 　（名前とレベルのみを持つ）
 * 
 *  学習ポイント
 * → シンプルなデータクラスの作り方
 * → toString()メソッドのオーバーライド
 * → getterメソッドの実装
 * 
 * @author JavaQuest
 * @version 1.0
 */
public class SortablePlayer {
	/** プレイヤーの名前 */
	private String name;
	/** プレイヤーのレベル */
	private int level;

	/**
	 * ソート可能プレイヤーのコンストラクタ
	 * 
	 * @param name プレイヤーの名前
	 * @param level プレイヤーのレベル
	 */
	public SortablePlayer(String name, int level) {
		this.name = name;
		this.level = level;
	}

	/**
	 * プレイヤーの名前を取得する
	 * 
	 * @return プレイヤーの名前
	 */
	public String getName() { return name; }
	
	/**
	 * プレイヤーのレベルを取得する
	 * 
	 * @return プレイヤーのレベル
	 */
	public int getLevel() { return level; }

	/**
	 * プレイヤー情報を文字列で表現する
	 * 
	 * 💡 学習ポイント
	 * → toString()メソッドのオーバーライド
	 * → オブジェクトを文字列で表示する方法
	 * 
	 * @return プレイヤー情報の文字列表現
	 */
	@Override
	public String toString() {
		return name + "(Lv." + level + ")";
	}
}

