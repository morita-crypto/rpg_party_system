package com.javaquest.model;

import java.util.HashMap;
import java.util.Map;

/**
 * インベントリクラス
 * 
 *  何をするクラス？
 * → ゲームのアイテムボックス
 * 　（アイテムを入手、使用、一覧表示）
 * 
 *  身近な例
 * → マイクラのインベントリ
 * 　「ポーション x5」「エリクサー x2」
 * 
 *  HashMap を使う理由
 * → アイテム名で個数を管理したいから
 * 　"ポーション" → 5個
 * 　"エリクサー" → 2個
 * 
 * @author JavaQuest
 * @version 1.0
 */
public class Inventory {
    /** アイテム名と個数のマッピング */
    private Map<String, Integer> items;
    /** インベントリの最大種類数 */
    private int maxCapacity;
    
    /**
     * インベントリのコンストラクタ
     * 
     * @param maxCapacity インベントリに入るアイテムの最大種類数
     */
    public Inventory(int maxCapacity) {
        this.items = new HashMap<>();
        this.maxCapacity = maxCapacity;
    }
    
    /**
     * インベントリにアイテムを追加する
     * 
     *  学習ポイント
     * → HashMap.containsKey()でキーの存在確認
     * → HashMap.getOrDefault()でデフォルト値の取得
     * → HashMap.put()で値の設定
     * 
     * @param name 追加するアイテムの名前
     * @param count 追加する個数
     * @return 追加に成功した場合true、容量不足で失敗した場合false
     */
    public boolean addItem(String name, int count) {
        if (!items.containsKey(name) && items.size() >= maxCapacity) {
            System.out.println("❌ インベントリが満杯です");
            return false;
        }
        
        int current = items.getOrDefault(name, 0);
        items.put(name, current + count);
        System.out.println("✅ " + name + " を " + count + " 個入手（合計: " + (current + count) + "）");
        return true;
    }
    
    /**
     * インベントリからアイテムを使用（削除）する
     * 
     *  学習ポイント
     * → HashMap.get()で値の取得
     * → HashMap.remove()でキーの削除
     * → 条件分岐でのエラーハンドリング
     * 
     * @param name 使用するアイテムの名前
     * @param count 使用する個数
     * @return 使用に成功した場合true、アイテムがないまたは不足の場合false
     */
    public boolean useItem(String name, int count) {
        if (!items.containsKey(name)) {
            System.out.println("❌ " + name + " を持っていません");
            return false;
        }
        
        int current = items.get(name);
        if (current < count) {
            System.out.println("❌ " + name + " が足りません（所持: " + current + "）");
            return false;
        }
        
        int newCount = current - count;
        if (newCount == 0) {
            items.remove(name);
        } else {
            items.put(name, newCount);
        }
        System.out.println("✅ " + name + " を " + count + " 個使用（残り: " + newCount + "）");
        return true;
    }
    
    /**
     * インベントリの内容を表示する
     * 
     *  学習ポイント
     * → HashMap.entrySet()でキーと値のペアを取得
     * → for-each文でMap.Entryの走査
     * → printf()で整形された出力
     */
    public void showInventory() {
        System.out.println("\n┌─────────────────────┐");
        System.out.println("│   🎒 インベントリ   │");
        System.out.println("├─────────────────────┤");
        
        if (items.isEmpty()) {
            System.out.println("│  アイテムなし       │");
        } else {
            for (Map.Entry<String, Integer> entry : items.entrySet()) {
                System.out.printf("│  %-12s x%-3d │%n", entry.getKey(), entry.getValue());
            }
        }
        
        System.out.println("└─────────────────────┘");
        System.out.println("種類: " + items.size() + " / " + maxCapacity);
    }
    
    /**
     * 指定したアイテムの所持数を取得する
     * 
     * @param name アイテム名
     * @return 所持数（持っていない場合0）
     */
    public int getItemCount(String name) {
        return items.getOrDefault(name, 0);
    }
    
    /**
     * インベントリにアイテムがあるかどうかを確認する
     * 
     * @param name アイテム名
     * @return アイテムがある場合true、ない場合false
     */
    public boolean hasItem(String name) {
        return items.containsKey(name) && items.get(name) > 0;
    }
}
