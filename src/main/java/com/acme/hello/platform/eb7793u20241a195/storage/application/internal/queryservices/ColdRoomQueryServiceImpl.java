package com.acme.hello.platform.eb7793u20241a195.storage.application.internal.queryservices;

import com.acme.hello.platform.eb7793u20241a195.storage.application.queries.GetAllColdRoomsQuery;
import com.acme.hello.platform.eb7793u20241a195.storage.application.queryservices.ColdRoomQueryService;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.aggregates.ColdRoom;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.repositories.ColdRoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ColdRoomQueryServiceImpl implements ColdRoomQueryService {
    private final ColdRoomRepository coldRoomRepository;

    public ColdRoomQueryServiceImpl(ColdRoomRepository coldRoomRepository) {
        this.coldRoomRepository = coldRoomRepository;
    }

    @Override
    public List<ColdRoom> handle(GetAllColdRoomsQuery query) {
        return coldRoomRepository.findAll();
    }
}
