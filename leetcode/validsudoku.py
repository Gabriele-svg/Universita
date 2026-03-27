def controlla_colonne(board, j):
        controllo = []
        i = 0
        while i < 9:
                if board[i][j] not in controllo and board[i][j] != '.':
                        controllo.append(board[i][j])
                elif board[i][j] in controllo and board[i][j] != '.':
                        return True #true che è sbagliata
                i += 1
        return False
                        

def controlla_righe(board, i):
        controllo = []
        j = 0
        while j < 9:
                if board[i][j] not in controllo and board[i][j] != '.':
                        controllo.append(board[i][j])
                elif board[i][j] in controllo and board[i][j] != '.':
                        return True
                j += 1
        return False
        
def controlla_quadrato(board, i_inizio, j_inizio):
        controllo = [] 
        i = i_inizio
        j = j_inizio
        while i < i_inizio + 3:
                if board[i][j] not in controllo and board[i][j] != '.':
                        controllo.append(board[i][j])
                elif board[i][j] in controllo and board[i][j] != '.':
                        return True
                i += 1
                j += 1
                if j == j_inizio + 3:
                        j = j_inizio
        return False

def isValidSudoku(board):
        quadrati = [0, 3, 6]
        for i in range(9):
                if controlla_righe(board, i):
                        return False
                for j in range(9):
                        if controlla_colonne(board, j):
                                return False
                        if i in quadrati and j in quadrati and controlla_quadrato(board, i, j):
                                return False
        return True


def main():
        board = [[".",".",".",".","5",".",".","1","."],
                 [".","4",".","3",".",".",".",".","."],
                 [".",".",".",".",".","3",".",".","1"],
                 ["8",".",".",".",".",".",".","2","."],
                 [".",".","2",".","7",".",".",".","."],
                 [".","1","5",".",".",".",".",".","."],
                 [".",".",".",".",".","2",".",".","."],
                 [".","2",".","9",".",".",".",".","."],
                 [".",".","4",".",".",".",".",".","."]]
        if isValidSudoku(board):
                print('petino')
        else: 
                print('petella')

main()