package org.gift.and.go.giftandgo.model;

import java.util.List;
import java.util.Map;

public class CollectionCatalogue {

    public static final CollectionConstraints TYPE_A_SHIRT = new CollectionConstraints(CollectionType.TYPE_A, ItemCategory.SHIRTS, 3);
    public static final CollectionConstraints TYPE_A_TROUSERS = new CollectionConstraints(CollectionType.TYPE_A, ItemCategory.TROUSERS, 2);

    public static final CollectionConstraints TYPE_B_SHIRT = new CollectionConstraints(CollectionType.TYPE_B, ItemCategory.SHIRTS, 5);
    public static final CollectionConstraints TYPE_B_TROUSERS = new CollectionConstraints(CollectionType.TYPE_B, ItemCategory.TROUSERS, 3);

    private static final Map<CollectionType, List<CollectionConstraints>> constraintsByTypeMap = Map.of(
            CollectionType.TYPE_A, List.of(TYPE_A_SHIRT, TYPE_A_TROUSERS),
            CollectionType.TYPE_B, List.of(TYPE_B_SHIRT, TYPE_B_TROUSERS)
    );

    public static List<CollectionConstraints> getConstraintsByType(CollectionType type) {
        return constraintsByTypeMap.get(type);
    }
}
