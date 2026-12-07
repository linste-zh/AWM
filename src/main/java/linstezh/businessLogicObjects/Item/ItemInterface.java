package linstezh.businessLogicObjects.Item;

import linstezh.businessLogicObjects.Section.Section;

import java.util.Date;

public interface ItemInterface extends Comparable<ItemInterface>{
        int getID();
        Section getSection();
        ItemTypes getType();
        int getPosition();
        String getDisplayText();
        String getAffectiveValue();
        Date getDisplayDate();
        void setDisplayDate(Date date);
        int compareTo(ItemInterface other);
}
