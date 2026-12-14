
package com.parkshare.service;

import java.util.List;

import com.parkshare.dto.SearchParkingRequestDTO;
import com.parkshare.dto.ParkingSearchResponseDTO;

public interface ParkingSearchService {

    List<ParkingSearchResponseDTO> searchParking(
            SearchParkingRequestDTO request);
}
