package com.javaquest.manager;

import java.util.ArrayList;
import java.util.List;

import com.javaquest.model.Player;

/**
 * パーティ管理クラス
 * 
 * 何をするクラス？
 * → パーティメンバー全員を管理する名簿
 * 　（追加、削除、検索、一覧表示）
 * 
 *  身近な例
 * → クラスの出席簿 or LINE グループの管理
 * 　「メンバー追加」「メンバー削除」「誰がいるか確認」
 * 
 *  ArrayList を使う理由
 * → メンバーの人数が変わるから！
 * 　配列 Player[4] だと4人固定で増やせない
 * 　ArrayList なら自由に追加・削除できる
 * 
 * @author JavaQuest
 * @version 1.0
 */
public class PartyManager {
    /** パーティメンバーのリスト */
    private List<Player> party;
    /** パーティの最大人数 */
    private int maxSize;
    
    /**
     * パーティマネージャーのコンストラクタ
     * 
     * @param maxSize パーティの最大人数（通常は4人）
     */
    public PartyManager(int maxSize) {
        this.party = new ArrayList<>();
        this.maxSize = maxSize;
    }
    
    /**
     * パーティにメンバーを追加する
     * 
     *  学習ポイント
     * → ArrayList.add()の使い方
     * → 条件分岐による制限チェック
     * 
     * @param player 追加するプレイヤー
     * @return 追加に成功した場合true、満員で失敗した場合false
     */
    public boolean addMember(Player player) {
        if (party.size() >= maxSize) {
            System.out.println("❌ パーティが満員です");
            return false;
        }
        party.add(player);
        System.out.println("✅ " + player.getName() + " が加わった！");
        return true;
    }
    
    /**
     * パーティからメンバーを削除する
     * 
     *  学習ポイント
     * → for-each文での検索
     * → ArrayList.remove()の使い方
     * → 文字列の比較（equals）
     * 
     * @param name 削除するプレイヤーの名前
     * @return 削除に成功した場合true、見つからない場合false
     */
    public boolean removeMember(String name) {
        for (Player p : party) {
            if (p.getName().equals(name)) {
                party.remove(p);
                System.out.println("💨 " + name + " が離脱した");
                return true;
            }
        }
        System.out.println("❌ " + name + " が見つかりません");
        return false;
    }
    
    /**
     * 名前でメンバーを検索する
     * 
     *  学習ポイント
     * → 線形検索の実装
     * → nullの適切な使用
     * 
     * @param name 検索するプレイヤーの名前
     * @return 見つかったプレイヤー、見つからない場合はnull
     */
    public Player findMember(String name) {
        for (Player p : party) {
            if (p.getName().equals(name)) {
                return p;
            }
        }
        return null;
    }
    
    /**
     * 指定したメンバーをレベルアップさせる
     * 
     *  学習ポイント
     * → メソッドの連携（findMember → levelUp）
     * → オブジェクトのメソッド呼び出し
     * 
     * @param name レベルアップするプレイヤーの名前
     * @return レベルアップに成功した場合true、見つからない場合false
     */
    public boolean levelUpMember(String name) {
        Player p = findMember(name);
        if (p != null) {
            p.levelUp();
            return true;
        }
        System.out.println("❌ " + name + " が見つかりません");
        return false;
    }
    
    /**
     * パーティメンバー一覧を表示する
     * 
     *  学習ポイント
     * → ArrayList.isEmpty()の使い方
     * → インデックス付きループ
     * → 整形された出力
     */
    public void showParty() {
        System.out.println("\n=== パーティメンバー ===");
        if (party.isEmpty()) {
            System.out.println("  メンバーなし");
            return;
        }
        for (int i = 0; i < party.size(); i++) {
            System.out.println("  [" + (i + 1) + "] " + party.get(i));
        }
        System.out.println("メンバー数: " + party.size() + " / " + maxSize);
    }
    
    /**
     * パーティの統計情報を表示する
     * 
     *  学習ポイント
     * → 集計処理の実装
     * → for-each文での合計計算
     * → 平均値の計算
     */
    public void showPartyStats() {
        System.out.println("\n=== パーティ統計 ===");
        if (party.isEmpty()) {
            System.out.println("  メンバーなし");
            return;
        }
        
        int totalHp = 0;
        int totalLevel = 0;
        for (Player p : party) {
            totalHp += p.getHp();
            totalLevel += p.getLevel();
        }
        
        System.out.println("メンバー数: " + party.size());
        System.out.println("総HP: " + totalHp);
        System.out.println("平均レベル: " + (totalLevel / party.size()));
    }
    
    /**
     * パーティメンバー数を取得する
     * 
     * @return 現在のパーティメンバー数
     */
    public int getPartySize() {
        return party.size();
    }
    
    /**
     * パーティの最大人数を取得する
     * 
     * @return パーティの最大人数
     */
    public int getMaxSize() {
        return maxSize;
    }
    
    /**
     * パーティが満員かどうかを確認する
     * 
     * @return 満員の場合true、空きがある場合false
     */
    public boolean isFull() {
        return party.size() >= maxSize;
    }
}