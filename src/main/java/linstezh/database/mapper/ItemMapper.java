package linstezh.database.mapper;

import linstezh.businessLogicObjects.Item.Item;
import linstezh.businessLogicObjects.Item.ItemInterface;
import linstezh.businessLogicObjects.Section.Section;
import linstezh.database.dbo.ItemDBO;

public class ItemMapper {
    public static ItemDBO toDBO(ItemInterface item){
        ItemDBO dbo = new ItemDBO();

        dbo.setID(item.getID());
        dbo.setSectionID(SectionMapper.toDBO(item.getSection()));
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
