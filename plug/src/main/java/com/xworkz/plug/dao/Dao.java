package com.xworkz.plug.dao;

import com.xworkz.plug.dto.*;

public interface Dao {

    String saveTimeCapsule(TimeCapsuleDto timeCapsuleDto);

    String saveSighting(UfoSightingDto sightingDto);

    String saveScore(ArcadeScoreDto arcadeScoreDto);

    String saveGhostLog(GhostLogDto ghostLogDto);

    int saveCyberOrder(CyberOrderDto cyberOrderDto);

    String saveBotEntry(BotEntryDto botEntryDto);
}
