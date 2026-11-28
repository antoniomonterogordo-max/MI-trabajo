NUMERO = 28590

print "Introduzca un número entero: "
num_usuario = gets.chomp.to_i

if num_usuario == 0
  puts "El número 0 no puede ser factor de ningún número."
elsif NUMERO % num_usuario == 0
  puts "El número #{num_usuario} ES un factor de #{NUMERO}."
else
  puts "El número #{num_usuario} NO es un factor de #{NUMERO}."
end