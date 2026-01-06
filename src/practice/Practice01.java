package practice;

import java.util.ArrayList;
import java.util.List;

/**
 * ArrayList基本練習クラス
 * 
 *  このクラスの目的
 * → ArrayListの基本操作を練習する
 * 　（追加、削除、表示）
 * 
 *  学習ポイント
 * → ArrayListの作成方法
 * → add()メソッドで要素追加
 * → remove()メソッドで要素削除
 * → for-each文で全要素表示
 * 
 * @author JavaQuest
 * @version 1.0
 */
public class Practice01 {
    
    /**
     * メインメソッド - ArrayListの基本操作を実習
     * 
     * 実習内容:
     * 1. ArrayListの作成
     * 2. 武器アイテムの追加
     * 3. 特定アイテムの削除
     * 4. 全アイテムの表示
     * 
     * @param args コマンドライン引数（使用しない）
     */
    public static void main(String[] args) {
        // 1. ArrayListを作成
        List<String> weapons = new ArrayList<>();
        
        // 2. 要素を追加
        weapons.add("剣");
        weapons.add("盾");
        weapons.add("弓");
        weapons.add("杖");
        
        // 3. "弓"を削除
        weapons.remove("弓");
        
        // 4. すべての要素を表示
        System.out.println("武器一覧: " + weapons);
        
        // for文での表示
        for (String weapon : weapons) {
            System.out.println("- " + weapon);
        }
    }
}