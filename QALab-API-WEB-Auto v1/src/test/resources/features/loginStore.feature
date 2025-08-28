#language: es
@testfeature
Característica: Login


  @testLogin
  Escenario: Iniciar sesión
    Dado que me encuentro en la página de la tienda My Store
    Y inicio sesión con las credenciales emeal: "josept_poter2@hotmail.com" y contraseña: "C4r4c4s.123*"
    Cuando navego a la categoria "Clothes" y subcategoria "Men"
    Y agrego 2 unidades del primer producto al carrito
    #Entonces valido en el popup la confirmación del producto agregado
    #Y valido en el popup que el monto total sea calculado correctamente
    #Cuando finalizo la compra
    #Entonces valido el titulo de la pagina del carrito
    #Y vuelvo a validar el calculo de precios en el carrito
