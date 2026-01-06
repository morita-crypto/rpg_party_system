package practice;

import java.util.ArrayList;

/**
 * アイテムマネージャー練習クラス
 * 
 *  このクラスの目的
 * → ArrayListを使ったアイテム管理の練習
 * 　（ゲームのインベントリのシンプル版）
 * 
 *  学習ポイント
 * → ArrayListの実用的な使い方
 * → インデックスを使ったアクセス
 * → isEmpty()、size()の活用
 * → ゲームらしい出力の作り方
 * 
 * @author JavaQuest
 * @version 1.0
 */
public class ItemManager {
    
    /**
     * メインメソッド - アイテム管理システムのデモンストレーション
     * 
     * 実演内容:
     * 1. アイテムの収集（ArrayListへの追加）
     * 2. アイテムの使用（ArrayListからの削除）
     * 3. インベントリ情報の表示
     * 4. アイテム一覧の表示
     * 
     * @param args コマンドライン引数（使用しない）
     */
    public static void main(String[] args) {
        // 1. ArrayListでアイテムを管理
        ArrayList<String> inventory = new ArrayList<>();
        
        // 2. アイテムを追加
        inventory.add("回復薬");
        inventory.add("マナポーション");
        inventory.add("鉄の剣");
        inventory.add("盾");
        inventory.add("パン");
        System.out.println("🎒 アイテムを収集しました！");
        
        // 3. 鉄の剣を使用（削除）
        boolean used = inventory.remove("鉄の剣");
        if (used) {
            System.out.println("⚔️ 鉄の剣で攻撃！");
        }
        
        // 4. アイテム数と最初のアイテムを表示
        System.out.println("🎒 所持アイテム数: " + inventory.size());
        if (!inventory.isEmpty()) {
            System.out.println("🥇 最初のアイテム: " + inventory.get(0));
        }
        
        // 5. 全アイテム一覧
        System.out.println("\n=== 所持アイテム一覧 ===");
        for (int i = 0; i < inventory.size(); i++) {
            System.out.println((i + 1) + ". " + inventory.get(i));
        }
    }
}