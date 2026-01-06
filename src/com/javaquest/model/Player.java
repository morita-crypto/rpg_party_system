package com.javaquest.model;

/**
 * プレイヤークラス
 * 
 *  何をするクラス？
 * → ゲームキャラ1人分のデータを管理
 * 　（名前、HP、レベル、職業）
 * 
 *  身近な例
 * → ポケモンのステータス画面みたいなもの
 * 　「ピカチュウ Lv.25 HP:80/100」
 * 
 * @author JavaQuest
 * @version 1.0
 */
public class Player {
    /** プレイヤーの名前 */
    private String name;
    /** プレイヤーの現在HP */
    private int hp;
    /** プレイヤーのレベル */
    private int level;
    /** プレイヤーの職業 */
    private String job;
    
    /**
     * プレイヤーのコンストラクタ
     * 
     * @param name プレイヤーの名前
     * @param hp 初期HP値
     * @param level 初期レベル
     * @param job 職業（勇者、戦士、魔法使いなど）
     */
    public Player(String name, int hp, int level, String job) {
        this.name = name;
        this.hp = hp;
        this.level = level;
        this.job = job;
    }
    
    /**
     * プレイヤーの名前を取得する
     * @return プレイヤーの名前
     */
    public String getName() { return name; }
    
    /**
     * プレイヤーの現在HPを取得する
     * @return 現在のHP値
     */
    public int getHp() { return hp; }
    
    /**
     * プレイヤーのレベルを取得する
     * @return 現在のレベル
     */
    public int getLevel() { return level; }
    
    /**
     * プレイヤーの職業を取得する
     * @return 職業名
     */
    public String getJob() { return job; }
    
    /**
     * プレイヤーのHPを回復させる
     * 
     *  学習ポイント
     * → フィールドの値を変更するメソッド
     * → ユーザーフレンドリーな出力
     * 
     * @param amount 回復するHP量
     */
    public void heal(int amount) {
        this.hp += amount;
        System.out.println("💚 " + name + " は " + amount + " 回復！（HP: " + hp + "）");
    }
    
    /**
     * プレイヤーにダメージを与える
     * 
     *  学習ポイント
     * → 条件分岐での値の制限（HPがマイナスにならないように）
     * 
     * @param damage 与えるダメージ量
     */
    public void takeDamage(int damage) {
        this.hp -= damage;
        if (this.hp < 0) this.hp = 0;
        System.out.println("💥 " + name + " は " + damage + " ダメージ！（HP: " + hp + "）");
    }
    
    /**
     * プレイヤーをレベルアップさせる
     * 
     *  学習ポイント
     * → インクリメント演算子の使用
     * → ユーザーへのフィードバック
     */
    public void levelUp() {
        level++;
        System.out.println("🎉 " + name + " がレベルアップ！ Lv." + level);
    }
    
    /**
     * プレイヤーが生きているかどうかを確認する
     * 
     *  学習ポイント
     * → boolean型の戻り値
     * → 条件式の結果を直接返す
     * 
     * @return HPが1以上の場合true、0以下の場合false
     */
    public boolean isAlive() {
        return hp > 0;
    }
    
    /**
     * プレイヤーの情報を文字列で表現する
     * 
     *  学習ポイント
     * → toString()メソッドのオーバーライド
     * → 文字列の連結
     * 
     * @return プレイヤー情報の文字列表現
     */
    @Override
    public String toString() {
        return name + " [" + job + "] Lv." + level + " HP:" + hp;
    }
    
    /**
     * プレイヤーの名前を変更する
     * 
     * @param name 新しい名前
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * プレイヤーのHPを直接設定する
     * 
     * @param hp 設定するHP値
     */
    public void setHp(int hp) {
        this.hp = Math.max(0, hp); // HPがマイナスにならないように制限
    }
}