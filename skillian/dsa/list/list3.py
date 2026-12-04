# Reverse an array

def reverseArr(arr=[3,5,7,9,2]):

    left = 0
    right = len(arr)-1

    while(left < right):

        arr[left],arr[right] = arr[right],arr[left]
        left = left+1
        right = right-1
        # print(arr,left, right)

    return arr


# move all zero's to end

def moveZeros(arr = [3,0,5,7,0,5]):
    
    position = 0

    for i in range(len(arr)):
        if(arr[i] != 0):
            arr[i], arr[position] = arr[position],arr[i]
            position+=1
        

    return arr
            
