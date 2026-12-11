package linstezh.database.mapper;

import linstezh.businessLogicObjects.Item.ExperimentItem;
import linstezh.businessLogicObjects.Item.Item;
import linstezh.database.dbo.ExperimentItemDBO;
import linstezh.database.dbo.ItemDBO;
import linstezh.exceptions.MapperForeignKeyMismatch;

import java.util.Objects;


public class ExperimentItemMapper {
    public static ExperimentItemDBO toDBO(ExperimentItem item, ItemDBO baseItem){
        if(!Objects.equals(item.getBaseItemID(), baseItem.getID())){
            throw new MapperForeignKeyMismatch("ID of experimentItem's baseItem != ID of baseItemDBO");
        }

        ExperimentItemDBO dbo = new ExperimentItemDBO();

        dbo.setID(item.getID());
        dbo.setBaseItem(baseItem);
        dbo.setMemoryChunk(item.getMemoryChunk());
        dbo.setCorrectEvaluation(item.getCorrectEvaluation());

        return dbo;
    }

    public static ExperimentItem fromDBO(ExperimentItemDBO itemDBO, Item baseItem){
        if(!Objects.equals(itemDBO.getBaseItemID(), baseItem.getID())){
            throw new MapperForeignKeyMismatch("ID of experimentItemDBO's baseItem != ID of baseItem");
        }

        return new ExperimentItem(
            itemDBO.getID(),
            baseItem,
            itemDBO.getMemoryChunk(),
            itemDBO.getCorrectEvaluation()
        );
    }
}
