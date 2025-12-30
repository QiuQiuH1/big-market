package cn.hq.infrastructure.persistent.dao;
import cn.hq.infrastructure.persistent.po.Strategy;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 抽奖策略Dao
 */
@Mapper
public interface IStrategyDao {
    List<Strategy> queryStrategyList();
}
