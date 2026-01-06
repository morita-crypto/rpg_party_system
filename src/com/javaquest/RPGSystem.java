package com.javaquest;

import java.util.ArrayList;
import java.util.List;

import com.javaquest.manager.PartyManager;
import com.javaquest.model.Inventory;
import com.javaquest.model.Player;

/**
 * RPGパーティシステムのメインクラス
 * 
 *  このクラスの役割
 * → RPGシステム全体のデモンストレーション
 * 　 ArrayList、パーティ管理、インベントリの使い方を実演
 * 
 *  身近な例
 * → ゲームの体験版やチュートリアル
 * 　 「こんな機能があります」を順番に見せる
 * 
 * @author JavaQuest
 * @version 1.0
 */
public class RPGSystem {
    
    /**
     * メインメソッド - プログラムの開始点
     * 各デモメソッドを順番に実行してシステムの機能を紹介
     * 
     * @param args コマンドライン引数（使用しない）
     */
    public static void main(String[] args) {
        RPGSystem system = new RPGSystem();
        
        // ArrayList基本デモ
        system.testArrayListBasics();
        
        // パーティ管理デモ
        system.testPartyManager();
        
        // インベントリデモ
        system.testInventory();
    }
    
    /**
     * ArrayList基本操作のデモンストレーション
     * 
     *  学習ポイント
     * → ArrayListの追加、取得、削除、走査の基本操作
     * 
     * 実演内容:
     * - アイテムの追加（add）
     * - アイテムの取得（get）
     * - アイテムの削除（remove）
     * - 全要素の走査（for-each文）
     */
    public void testArrayListBasics() {
        System.out.println("=== ArrayList 基本操作 ===\n");
        
        List<String> items = new ArrayList<>();
        
        // 追加
        items.add("ポーション");
        items.add("エリクサー");
        items.add("フェニックスの尾");
        System.out.println("アイテムリスト: " + items);
        
        // 取得
        System.out.println("最初のアイテム: " + items.get(0));
        
        // 削除
        items.remove("エリクサー");
        System.out.println("削除後: " + items);
        
        // 走査
        System.out.println("\n全アイテム:");
        for (String item : items) {
            System.out.println("  - " + item);
        }
    }
    
    /**
     * パーティ管理システムのデモンストレーション
     * 
     *  学習ポイント
     * → オブジェクト指向とArrayListを組み合わせた実用例
     * 
     * 実演内容:
     * - パーティメンバーの追加
     * - パーティ情報の表示
     * - メンバーの検索
     * - レベルアップ処理
     * - メンバーの削除
     */
    public void testPartyManager() {
        System.out.println("\n\n=== パーティ管理 ===\n");
        
        PartyManager manager = new PartyManager(4);
        
        // メンバー追加
        manager.addMember(new Player("勇者アレン", 150, 5, "勇者"));
        manager.addMember(new Player("戦士ベルン", 180, 8, "戦士"));
        manager.addMember(new Player("魔法使いクレア", 100, 3, "魔法使い"));
        manager.addMember(new Player("僧侶ダイアン", 120, 4, "僧侶"));
        
        manager.showParty();
        manager.showPartyStats();
        
        // メンバー検索
        System.out.println("\n【メンバー検索】");
        Player found = manager.findMember("戦士ベルン");
        if (found != null) {
            System.out.println("✅ 見つかった: " + found);
        }
        
        // レベルアップ
        System.out.println("\n【レベルアップ】");
        manager.levelUpMember("魔法使いクレア");
        
        // メンバー削除
        System.out.println("\n【メンバー削除】");
        manager.removeMember("戦士ベルン");
        manager.showParty();
    }
    
    /**
     * インベントリシステムのデモンストレーション
     * 
     *  学習ポイント
     * → HashMapを使ったアイテム管理の実用例
     * 
     * 実演内容:
     * - アイテムの追加（個数管理）
     * - インベントリの表示
     * - アイテムの使用
     * - 在庫の更新
     */
    public void testInventory() {
        System.out.println("\n\n=== インベントリ ===\n");
        
        Inventory inv = new Inventory(10);
        
        // アイテム追加
        inv.addItem("ポーション", 5);
        inv.addItem("エリクサー", 2);
        inv.addItem("フェニックスの尾", 1);
        
        inv.showInventory();
        
        // アイテム使用
        System.out.println("\n【アイテム使用】");
        inv.useItem("ポーション", 2);
        
        inv.showInventory();
    }
}

