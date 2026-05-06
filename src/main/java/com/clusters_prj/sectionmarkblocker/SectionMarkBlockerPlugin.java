package com.clusters_prj.sectionmarkblocker;

import com.clusters_prj.sectionmarkblocker.listeners.CommandBlockListener;
import com.clusters_prj.sectionmarkblocker.listeners.PlayerCommandListener;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * SectionMarkBlocker - セクションマーク（§）によるサーバークラッシュを防止するプラグイン
 * 
 * コマンドブロック、チャットコマンド、その他のコマンド実行パスから
 * セクションマークが検知された場合、実行をキャンセルし警告を表示します。
 */
public class SectionMarkBlockerPlugin extends JavaPlugin {

    private static final String SECTION_MARK = "§";
    private static final String PLUGIN_PREFIX = "[SectionMarkBlocker]";

    @Override
    public void onEnable() {
        getLogger().info(PLUGIN_PREFIX + " プラグインが有効になりました");
        
        // イベントリスナーの登録
        registerListeners();
        
        getLogger().info(PLUGIN_PREFIX + " セクションマークチェック機構を起動");
    }

    @Override
    public void onDisable() {
        getLogger().info(PLUGIN_PREFIX + " プラグインが無効になりました");
    }

    /**
     * すべてのイベントリスナーを登録
     */
    private void registerListeners() {
        // コマンドブロック（ServerCommandEvent）のリスナー
        Bukkit.getPluginManager().registerEvents(
                new CommandBlockListener(this), 
                this
        );
        
        // プレイヤーコマンド（PlayerCommandPreprocessEvent）のリスナー
        Bukkit.getPluginManager().registerEvents(
                new PlayerCommandListener(this), 
                this
        );
    }

    /**
     * コマンド内にセクションマークが含まれているかチェック
     * 
     * @param command チェック対象のコマンド文字列
     * @return セクションマークが含まれている場合 true
     */
    public static boolean containsSectionMark(String command) {
        return command.contains(SECTION_MARK);
    }

    /**
     * セクションマーク検知時のコンソール警告ログを出力
     * 
     * @param command 検知されたコマンド
     * @param source コマンドの発信元（例: "Command Block", "Player"）
     */
    public void logSectionMarkDetected(String command, String source) {
        getLogger().warning(
                "セクションマークを含むコマンドが検知されました！ " +
                "[Source: " + source + "] " +
                "[Command: " + command + "]"
        );
    }
}
