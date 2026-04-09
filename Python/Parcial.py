# Hallar el area y el volumen de la esfera
print("Autor = Dearly Cuadro")
print("Hallar el area y el volumen de la esfera")
print("radio = ", end='')
r = float(input())
if r > 0:
    a = 4 * 3.14 * r ** 2
    v = (4/3) * 3.14 * r ** 3
    print(f"Area = {a}")
    print(f"Volumen = {v}")
else:
    print("El radio debe ser positivo")