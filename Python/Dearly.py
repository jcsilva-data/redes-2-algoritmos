print('Leer un número entero de 4 dígitos')

n = int(input('n = '))

if (-9999 <= n <= -1000) or (1000 <= n <= 9999):  # Verificamos si tiene 4 dígitos
    print('Sí es un número entero de 4 dígitos')

    if n > 0:
        ud = n % 10  # Último dígito
        print('Último dígito =', ud)

        dosud = n % 100  # Últimos dos dígitos
        print('Dos últimos dígitos =', dosud)

        rc = dosud ** (1/2)  # Raíz cuadrada
        print('Raíz cuadrada de los 2 últimos dígitos =', rc) # Si el número es negativo, operar con los primeros dos dígitos 
    
    else:
        ud = -n % 10  # Último dígito
        print('Último dígito =', ud)

        dosud = -n % 100  # Últimos dos dígitos
        print('Dos últimos dígitos =', dosud)

        dospd = (-n - dosud)/100 # Primeros dos dígitos (ya que n es negativo, este valor también será negativo)
        print('Dos primeros dígitos =', dospd)

        cdospd = (dospd ** 2)  # Cuadrado de los primeros dos dígitos
        print('Cuadrado de los 2 primeros dígitos =', cdospd)
else:
    print('No es un número entero de 4 dígitos')