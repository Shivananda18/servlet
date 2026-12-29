package com.xworkz.plug.service;

import com.xworkz.plug.dao.Dao;
import com.xworkz.plug.dao.DaoImpl;
import com.xworkz.plug.dto.*;

public class ServiceImpl implements Service{

    Dao dao=new DaoImpl();
    @Override
    public String saveTimeCapsule(TimeCapsuleDto timeCapsuleDto) {
        return dao.saveTimeCapsule(timeCapsuleDto);

    }

    @Override
    public String saveSighting(UfoSightingDto sightingDto) {
        return dao.saveSighting(sightingDto);
    }

    @Override
    public String saveScore(ArcadeScoreDto arcadeScoreDto) {
        return dao.saveScore(arcadeScoreDto);
    }

    @Override
    public String saveGhostLog(GhostLogDto ghostLogDto) {
        return dao.saveGhostLog(ghostLogDto);
    }

    @Override
    public int saveCyberOrder(CyberOrderDto cyberOrderDto) {
        return dao.saveCyberOrder(cyberOrderDto);
    }

    @Override
    public String saveBotEntry(BotEntryDto botEntryDto) {
        return dao.saveBotEntry(botEntryDto);
    }
}
