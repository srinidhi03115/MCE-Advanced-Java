package edu.mce.srinidhi.mobileshop.interfaces;

import edu.mce.srinidhi.mobileshop.models.Mobile;
import java.util.List;

public interface MobileCRUD {
    int createMobile(Mobile mobile);
    List<Mobile> readMobiles();
    int updateMobile(Mobile mobile);
    int deleteMobile(long id);
    Mobile readMobile(long id);
}
