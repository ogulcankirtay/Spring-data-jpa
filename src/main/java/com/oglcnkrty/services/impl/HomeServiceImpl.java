package com.oglcnkrty.services.impl;

import com.oglcnkrty.dto.DtoHome;
import com.oglcnkrty.dto.DtoRoom;
import com.oglcnkrty.entities.Home;
import com.oglcnkrty.entities.Room;
import com.oglcnkrty.repository.HomeRepository;
import com.oglcnkrty.services.IHomeService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HomeServiceImpl implements IHomeService {
    @Autowired
    private HomeRepository homeRepository;

    @Override
    public DtoHome findById(Long id) {
        DtoHome dtoHome = new DtoHome();
        Optional<Home> optional = homeRepository.findById(id);
        if (optional.isPresent()) {
            BeanUtils.copyProperties(optional.get(), dtoHome);
            List<Room> roomList = optional.get().getRoom();
            if (roomList != null && !roomList.isEmpty()) {
                for (Room room : roomList) {
                    DtoRoom dtoRoom = new DtoRoom();
                    BeanUtils.copyProperties(room, dtoRoom);
                    dtoHome.getRoomList().add(dtoRoom);
                }
            }
            return dtoHome;
        }
        return null;
    }
}
