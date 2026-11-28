# Constantes de cambio
TASA_DOLAR = 1.42
TASA_LIBRA = 87.13 / 100.0
TASA_YEN = 113.86
TASA_PESETA = 166.386

print "Introduzca la cantidad en euros: "
euros = gets.chomp.to_f

dolares = euros * TASA_DOLAR
libras = euros * TASA_LIBRA
yenes = euros * TASA_YEN
pesetas = euros * TASA_PESETA

puts "Dolares: #{dolares} $"
puts "Libras: #{libras} £"
puts "Yenes: #{yenes} ¥"
puts "Pesetas: #{pesetas} pts"