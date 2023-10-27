package com.yq.service;

import com.yq.pojo.Informations;
import com.yq.pojo.Replies;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

public interface InformationsService { /**
 *A.查询所有资讯并按最后回复时间降序
 * @return
 */
Informations selectIns();

    /**
     * 根据资讯 id 查询指定资讯的详细信息及其全部回复信息
     */
    Informations selectInsandRepliesInfo(Long id);

    /**
     * C.修改指定资讯的查看次数
     */
    void modifyViewCount(Integer count);

    /**
     * D.保存回复信息
     */
    void insertContent(Replies replies);

    /**
     * 修改指定资讯的回复次数及最后回复时间
     */
    void modifyReplyCountAndLastPostTime(Informations informations);

}
