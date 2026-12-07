package linstezh.ui.adapters;

import linstezh.businessLogicObjects.Item.ItemInterface;

public class TextDistractorItemAdapter {
    private final ItemInterface baseItem;
    private final String displayText;
    private final Integer position;

    public TextDistractorItemAdapter(ItemInterface item){
        this.baseItem = item;
        this.displayText = item.getDisplayText();
        this.position = item.getPosition();
    }

    public ItemInterface getBaseItem() {
        return baseItem;
    }

    public String readDisplayText(){
        return displayText;
    }

    public Integer readPosition(){
        return position;
    }
}
