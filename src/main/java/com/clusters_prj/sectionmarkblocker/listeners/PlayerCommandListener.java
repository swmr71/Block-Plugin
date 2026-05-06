package com.clusters_prj.sectionmarkblocker.listeners;

import com.clusters_prj.sectionmarkblocker.SectionMarkBlockerPlugin;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

/**
 * プレイヤーがチャット欄から直接入力したコマンドを監視
 * 
 * PlayerCommandPreprocessEvent を使用することで、プレイヤーからの
 * すべてのコマンド実行（/で始まるメッセージ）をキャッチできます
 */
public class PlayerCommandListener implements Listener {

    private final SectionMarkBlockerPlugin plugin;

    public PlayerCommandListener(SectionMarkBlockerPlugin plugin) {
        this.plugin = plugin;
    }

    /**
     * PlayerCommandPreprocessEvent: プレイヤーからのコマンド実行を監視
     * 
     * 優先度を HIGHEST にすることで、他のプラグインより先にチェック可能
     * キャンセルした場合、他のリスナーと実際の実行は行われません
     */
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerCommand(PlayerCommandPreprocessEvent event) {
        Player player = event.getPlayer();
        String message = event.getMessage();
        
        // コマンドの実際の部分を抽出（先頭の / を削除）
        String command = message.startsWith("/") ? message.substring(1) : message;
        
        // セクションマークが含まれているかチェック
        if (SectionMarkBlockerPlugin.containsSectionMark(command)) {
            // コマンドの実行をキャンセル
            event.setCancelled(true);
            
            // プレイヤーにエラーメッセージを送信（赤色）
            player.sendMessage(
                    Component.text(
                            "セクションマーク（§）を含むコマンドは実行できません。",
                            NamedTextColor.RED
                    )
            );
            
            // コンソールに警告を表示
            plugin.logSectionMarkDetected(command, "Player: " + player.getName());
        }
    }
}
