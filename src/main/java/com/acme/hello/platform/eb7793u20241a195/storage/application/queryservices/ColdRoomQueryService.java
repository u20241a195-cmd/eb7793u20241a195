package com.acme.hello.platform.eb7793u20241a195.storage.application.queryservices;

import com.acme.hello.platform.eb7793u20241a195.storage.application.queries.GetAllColdRoomsQuery;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.aggregates.ColdRoom;

import java.util.List;

public interface ColdRoomQueryService {
    List<ColdRoom> handle(GetAllColdRoomsQuery query);
}
