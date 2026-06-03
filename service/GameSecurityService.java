package org.example.ex5.service;


import org.springframework.stereotype.Service;

@Service("gameSecurityService")
public class GameSecurityService {



    public boolean canModerateGame(Long gameId, String username) {

        // TODO: kiểm tra moderator có được phân công quản lý game hay không

        return true;

    }
    public boolean canPurchaseItem(Long itemId, String username) {

        // TODO: kiểm tra điều kiện mua item

        return true;

    }

}
