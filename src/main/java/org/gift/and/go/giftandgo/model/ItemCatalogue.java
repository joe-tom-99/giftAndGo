package org.gift.and.go.giftandgo.model;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class ItemCatalogue {

    public static final Item SH_S_BL  = new Item("SH-S-BL",  "Blue", Size.S,  25.00, ItemCategory.SHIRTS);
    public static final Item SH_M_BL  = new Item("SH-M-BL",  "Blue", Size.M,  25.00, ItemCategory.SHIRTS);
    public static final Item SH_L_BL  = new Item("SH-L-BL",  "Blue", Size.L,  25.00, ItemCategory.SHIRTS);
    public static final Item SH_XL_BL = new Item("SH-XL-BL", "Blue", Size.XL, 27.00, ItemCategory.SHIRTS);

    public static final Item TR_S_BK  = new Item("TR-S-BK",  "Black", Size.S,  45.00, ItemCategory.TROUSERS);
    public static final Item TR_M_BK  = new Item("TR-M-BK",  "Black", Size.M,  45.00, ItemCategory.TROUSERS);
    public static final Item TR_L_BK  = new Item("TR-L-BK",  "Black", Size.L,  45.00, ItemCategory.TROUSERS);
    public static final Item TR_XL_BK = new Item("TR-XL-BK", "Black", Size.XL, 47.00, ItemCategory.TROUSERS);

    private static final Map<String, Item> ITEMS = Map.of(
            "SH-S-BL",  SH_S_BL,
            "SH-M-BL",  SH_M_BL,
            "SH-L-BL",  SH_L_BL,
            "SH-XL-BL", SH_XL_BL,
            "TR-S-BK",  TR_S_BK,
            "TR-M-BK",  TR_M_BK,
            "TR-L-BK",  TR_L_BK,
            "TR-XL-BK", TR_XL_BK
    );

    public static Item getItemBySku(String skuCode) {
        return ITEMS.get(skuCode);
    }
}