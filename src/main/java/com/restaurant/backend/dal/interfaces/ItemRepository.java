xpackage com.restaurant.backend.dal.interfaces;

import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.bll.enums.Status;

import java.util.List;
import java.util.Optional;

public interface ItemRepository {

    ItemDomain save(ItemDomain item);

    List<ItemDomain> findByStatus(Status status);

    Optional<ItemDomain> findById(Long id);

    boolean existsById(Long id);

    List<ItemDomain> findDistinctBySubCategory(String subCategory);


    List<ItemDomain> findAll();

    List<ItemDomain> findTop5ByStatusOrderByTotalOrderedDesc(Status status);

    void incrementTotalOrdered(Long itemId, int quantity);
}
