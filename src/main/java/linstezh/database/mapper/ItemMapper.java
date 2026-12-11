package linstezh.database.mapper;

import linstezh.businessLogicObjects.Item.Item;
import linstezh.businessLogicObjects.Item.ItemInterface;
import linstezh.businessLogicObjects.Section.Section;
import linstezh.database.dbo.ItemDBO;
import linstezh.database.dbo.SectionDBO;
import linstezh.exceptions.MapperForeignKeyMismatch;

import java.util.Objects;

/*
    Note: Experiment Items must be further processed
 */
public class ItemMapper {
    public static ItemDBO toDBO(ItemInterface item, SectionDBO section){
        if(!Objects.equals(item.getSectionID(), section.getID())){
            throw new MapperForeignKeyMismatch("ID of item's section (" + item.getSectionID() + ") != ID of sectionDBO (" + section.getID() + ")");
        }

        ItemDBO dbo = new ItemDBO();

        dbo.setID(item.getID());
        dbo.setSection(section);
        dbo.setType((item.getType()));
        dbo.setPosition(item.getPosition());
        dbo.setDisplayText(item.getDisplayText());
        dbo.setAffectiveValue(item.getAffectiveValue());

        return dbo;
    }

    public static Item fromDBO(ItemDBO itemDBO, Section section){
        if(!Objects.equals(itemDBO.getSectionID(), section.getID())){
            throw new MapperForeignKeyMismatch("ID of itemDBO's section (" + itemDBO.getSection() + ") != ID of section (" + section.getID() + ")");
        }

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
