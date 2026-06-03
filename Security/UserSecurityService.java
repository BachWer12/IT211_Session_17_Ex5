package org.example.ex5.Security;


import org.springframework.stereotype.Service;

@Service("userSecurityService")
public class UserSecurityService {
    public boolean isCommentOwner(

            Long commentId,

            String username) {

        // TODO: kiểm tra comment có thuộc user không

        return true;

    }
}
