package com.yq.dao;

import com.yq.pojo.Informations;
import com.yq.pojo.Replies;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

/**
 * 资讯
 */
public interface InformationsDao {
    /**
     *A.查询所有资讯并按最后回复时间降序
     * @return
     */
    @Select("select * from informations order by lastPostTime Desc")
    Informations selectIns();

    /**
     * 根据资讯 id 查询指定资讯的详细信息及其全部回复信息
     */
    @Select("select informations.*,replies.content from replies,informations where informations.id = #{id} and replies.infoId = #{id}")
    Informations selectInsandRepliesInfo(Long id);

    /**
     * C.修改指定资讯的查看次数
     */
    @Update("update informations set viewCount = #{count}")
    void modifyViewCount(Integer count);

    /**
     * D.保存回复信息
     */
    @Insert("insert into replies values(null,#{replies.context},#{replies.replyTime},#{replies.infoId})")
    void insertContent(Replies replies);

    /**
     * 修改指定资讯的回复次数及最后回复时间
     */
    @Update("update informations set replyCount = #{informations.replyCount}")
    void modifyReplyCountAndLastPostTime(Informations informations);

}
