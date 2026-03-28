def checking_perfect_squares(all_list):
    for number in all_list:
        sum(all_list[0])
        sum(all_list[1])
        if  sum(all_list[0])  == sum(all_list[1]):
            return True
        else:
            return False


all_list = [[5,4,1],[2,6,2],[9,0,9]]
print(checking_perfect_squares(all_list))