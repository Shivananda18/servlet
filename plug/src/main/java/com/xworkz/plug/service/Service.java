package com.xworkz.plug.service;

import com.xworkz.plug.dto.*;

public interface Service {

    String saveTimeCapsule(TimeCapsuleDto timeCapsuleDto);

    String saveSighting(UfoSightingDto sightingDto);

    String saveScore(ArcadeScoreDto arcadeScoreDto);

    String saveGhostLog(GhostLogDto ghostLogDto);

    int saveCyberOrder(CyberOrderDto cyberOrderDto);

    String saveBotEntry(BotEntryDto botEntryDto);
}
