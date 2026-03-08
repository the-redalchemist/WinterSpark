package ch.wyss.winterSpark.utils;

import org.bukkit.entity.Player;

public enum Lang {
    NO_PERMISSION("§cDu hast keine Berechtigung für diesen Befehl", "§cYou do not have permission for this command"),
    NO_COST_PROVIDED("§cBitte gib einen Preis an", "§cPlease provide a cost amount"),
    INVALID_BLOCK("§cUngültiger Block", "§cInvalid block"),
    BLOCK_ADDED_TO_LIST("§aBlock zur Liste hinzugefügt: ", "§aBlock added to List: "),
    BLOCK_REMOVED_FROM_LIST("§aBlock von der Liste entfernt: ", "§aBlock removed from List: "),
    BLOCK_ALREADY_IN_LIST("§cBlock ist bereits in der Liste: ", "§cBlock is already in the list: "),
    BLOCK_NOT_IN_LIST("§cBlock ist nicht in der Liste: ", "§cBlock is not in the list: "),
    NO_VALID_ACTION("§cBitte gebe eine gültige Aktion an", "§cPlease provide a valid action"),
    NO_BLOCK_PROVIDED("§cBitte stellen Sie einen Block zum sparken bereit", "§cPlease provide a block to spark"),
    ADDED_CONSUME_MATERIAL("§aVerbrauchsmaterial hinzugefügt: ", "§aConsume material added: "),
    NO_VALID_NUMBER("§cBitte geben Sie eine gültige Nummer an", "§cPlease provide a valid number"),
    CHANGED_COST_AMOUNT("§aPreis geändert auf: ", "§aChanged cost amount to: "),
    NOT_ENOUGH_ITEMS("§cDu hast nicht genug %item% um den Block zu sparken, du brauchst %amount% %item% um den Block zu sparken",
            "§cNot enough %item% to spark the block, you need %amount% %item% to light the block"),
    ;

    private final String deTranslation;
    private final String enTranslation;

    Lang(String deTranslation, String enTranslation) {
        this.deTranslation = deTranslation;
        this.enTranslation = enTranslation;
    }

    public String getTranslation(Player player) {
        String language = player.getLocale().split("_")[0];
        if (language.equals("de")) {
            return deTranslation;
        } else {
            return enTranslation;
        }
    }
}
