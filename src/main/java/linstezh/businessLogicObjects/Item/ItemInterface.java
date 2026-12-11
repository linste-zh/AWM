package linstezh.businessLogicObjects.Item;

import linstezh.businessLogicObjects.Section.Section;

import java.util.Date;

public interface ItemInterface extends Comparable<ItemInterface>{
        Integer getID();
        Section getSection();
        Integer getSectionID();
        ItemTypes getType();
        Integer getPosition();
        String getDisplayText();
        String getAffectiveValue();
        Date getDisplayDate();
        void setDisplayDate(Date date);
        int compareTo(ItemInterface other);
}
