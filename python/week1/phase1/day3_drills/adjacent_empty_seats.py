seats = [
    [1, 0, 0, 1, 1],
    [0, 1, 0, 1, 0],
    [0, 0, 0, 1, 0],
    [1, 1, 1, 0, 0]
    ]

for row in range(0, len(seats)):
    start = 0
    next = 1
    while next < len(seats[row]):
        if seats[row][start] == 0 and seats[row][next] == 0:
            print(f"Empty Adjacent seat at row{row} column: {start} and {next}")
        start+=1
        next+=1

