package cn.hq.infrastructure.persistent.dao;
import cn.hq.infrastructure.persistent.po.Award;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @description 奖品表Dao
 */
@Mapper
public interface IAwardDao {
    List<Award> queryAwardList();
}
