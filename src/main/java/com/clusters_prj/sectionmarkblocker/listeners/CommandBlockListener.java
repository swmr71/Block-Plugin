package com.clusters_prj.sectionmarkblocker.listeners;

import com.clusters_prj.sectionmarkblocker.SectionMarkBlockerPlugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.server.ServerCommandEvent;

/**
 * コマンドブロック（およびコマンドブロック付きトロッコ）からの実行を監視
 * 
 * ServerCommandEvent を使用することで、以下を監視できます：
 * - コマンドブロック
 * - コマンドブロック付きトロッコ
 * - 関数/実行機構からのコマンド実行
 */
public class CommandBlockListener implements Listener {

    private final SectionMarkBlockerPlugin plugin;

    public CommandBlockListener(SectionMarkBlockerPlugin plugin) {
        this.plugin = plugin;
    }

    /**
     * ServerCommandEvent: コマンドブロック等からのコマンド実行を監視
     * 
     * 優先度を HIGHEST にすることで、他のプラグインより先にチェック可能
     * キャンセルした場合、他のリスナーと実際の実行は行われません
     */
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onServerCommand(ServerCommandEvent event) {
        String command = event.getCommand();
        
        // セクションマークが含まれているかチェック
        if (SectionMarkBlockerPlugin.containsSectionMark(command)) {
            // コマンドの実行をキャンセル
            event.setCancelled(true);
            
            // コンソールに警告を表示
            plugin.logSectionMarkDetected(command, "ServerCommand (Block/Cart/Function)");
        }
    }
}
