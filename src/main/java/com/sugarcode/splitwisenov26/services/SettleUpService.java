package com.sugarcode.splitwisenov26.services;

import com.sugarcode.splitwisenov26.models.Expense;
import com.sugarcode.splitwisenov26.models.User;
import com.sugarcode.splitwisenov26.models.UserExpense;
import com.sugarcode.splitwisenov26.repositories.UserExpenseRepository;
import com.sugarcode.splitwisenov26.repositories.UserRepository;
import com.sugarcode.splitwisenov26.strategies.HeapSettleUpStrategy;
import com.sugarcode.splitwisenov26.strategies.SettleUpStrategy;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SettleUpService {
    private final UserRepository userRepository;
    private final UserExpenseRepository userExpenseRepository;
    private final HeapSettleUpStrategy settleUpStrategy ;
    public SettleUpService(UserRepository userRepository, UserExpenseRepository userExpenseRepository, HeapSettleUpStrategy settleUpStrategy) {
        this.userRepository = userRepository;
        this.userExpenseRepository = userExpenseRepository;
        this.settleUpStrategy = settleUpStrategy;
    }

    public List<Expense> settleUpUser(Long userid) throws Exception {
        /*
        1. Get the user with the given userId
        2. Get all the expenses in which this user is involved
        3. Iterate through all the expenses and find out who has paid
        extra/lesser for every user involved in the above list of expenses
        4. Use the Min/Max Heap algorithm to find out the list of transactions required to settle up the user
         */
       Optional<User> userOptional = userRepository.findById(userid);
       if(!userOptional.isPresent()) {
           throw new Exception("User not found");
       }
       User user = userOptional.get();

       List<UserExpense> userExpenses = userExpenseRepository.findByUser(user);
       //for U1 it will return E1(PAIDBY), E1(HADTOPAY), E2(PAIDBY), E2(HADTOPAY)

        //[2,2,3,3,4,5,4,5]

//       //Remove the duplicate so we get only E1 and E2
//       Set<Expense> expenseSet = new HashSet<>();
//       for(UserExpense userExpense:  userExpenses) {
//           expenseSet.add(userExpense.getExpense());
//       }
//
//       List<Expense> finalExpenses = expenseSet.stream().toList();

       return settleUpStrategy.settleUp(userExpenses);
    }

    /*

Expense(E1) -> Dinner

u1, u2, u3, u4

PaidBy <E1, U1, 800>; <E1, U3, 1200>
HadToPay <E1, U1, 500>; <E1, U2, 500>; <E1, U3, 500>; <E1, U4, 500>

---------------------------
Expense(E2) -> Scuba

u1, u2, u3, u4

PaidBy <E2, U1, 800>; <E2, U3, 1200>
HadToPay <E2, U1, 500>; <E2, U2, 500>; <E2, U3, 500>; <E2, U4, 500>

------------------------------------
settleUp -> U3

Get all the UserExpenses in which U3 is involved
<E1, U3, 1200> -> paidBy
<E1, U3, 500> -> HadToPay

<E2, U3, 1200>-> paidBy
<E2, U3, 500> -> HadToPay


 */
}
