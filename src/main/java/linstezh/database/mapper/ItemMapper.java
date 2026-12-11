package linstezh.database.mapper;

import linstezh.businessLogicObjects.Item.Item;
import linstezh.businessLogicObjects.Item.ItemInterface;
import linstezh.businessLogicObjects.Section.Section;
import linstezh.database.dbo.ItemDBO;
import linstezh.database.dbo.SectionDBO;

/*
    Note: Experiment Items must be further processed
 */
public class ItemMapper {
    public static ItemDBO toDBO(ItemInterface item, SectionDBO section){
        ItemDBO dbo = new ItemDBO();

        dbo.setID(item.getID());
        dbo.setSectionID(section);
        dbo.setType((item.getType()));
        dbo.setPosition(item.getPosition());
        dbo.setDisplayText(item.getDisplayText());
        dbo.setAffectiveValue(item.getAffectiveValue());

        return dbo;
    }

    public static Item fromDBO(ItemDBO itemDBO, Section section){
        return new Item(
            itemDBO.getID(),
            section,
            itemDBO.getType(),
            itemDBO.getPosition(),
            itemDBO.getDisplayText(),
            itemDBO.getAffectiveValue()
        );
    }
}
