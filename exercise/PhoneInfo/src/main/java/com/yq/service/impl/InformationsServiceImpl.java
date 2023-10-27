package com.yq.service.impl;

import com.yq.dao.InformationsDao;
import com.yq.pojo.Informations;
import com.yq.pojo.Replies;
import com.yq.service.InformationsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class InformationsServiceImpl implements InformationsService {
    @Autowired
    private InformationsDao informationsDao;
    @Override
    public Informations selectIns() {
        return informationsDao.selectIns();
    }

    @Override
    public Informations selectInsandRepliesInfo(Long id) {
        return informationsDao.selectInsandRepliesInfo(id);
    }

    @Override
    public void modifyViewCount(Integer count) {
        informationsDao.modifyViewCount(count);
    }

    @Override
    public void insertContent(Replies replies) {
        informationsDao.insertContent(replies);
    }

    @Override
    public void modifyReplyCountAndLastPostTime(Informations informations) {
        informationsDao.modifyReplyCountAndLastPostTime(informations);
    }
}
