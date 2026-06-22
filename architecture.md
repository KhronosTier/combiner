@startuml

'-------Models-------

package com.khronostier.model {
  +class Server{
    - Long id
    - String serverName
    - String ip
    - StatusServer status
  }
}

package com.khronostier.model.enums {
  +enum StatusServer {
    ATIVO
    INATIVO
  }
}

package com.khronostier.model {
  +class Service {
    - Long id
    - Server server
    - String serviceName
    - StatusService status
  }
}

package com.khronostier.model.enums {
  +enum StatusService {
    ACTIVE_RUNNING
    ACTIVE_EXITED
    INACTIVE
    FAILED
  }
}

'-------Repositorys-------

package com.khronostier.repository {
  +interface ServerRepository { 
  }
}

'-------DTOs-------

package com.khronostier.dto {
  +class ServerRequestDTO {
    - String serverName
    - String ip
  }
}

package com.khronostier.dto {
  +class ServerResponseDTO {
    - Long id
    - String serverName
    - String ip
    - StatusServer status
  }
}

'-------Services-------

package com.khronostier.service {
  +class ServerService {
    -ServerRepository serverRepository
    +ServerResponseDTO createServer(ServerRequestDTO dto)
  }
}

'-------Controllers-------

package com.khronostier.controller {
  +class ServerController {
    - ServerService serverService
    + ResponseEntity<ServerResponseDTO> save()
  }
}

'-------Relational------

com.khronostier.model.Server .> com.khronostier.model.enums.StatusServer
com.khronostier.model.Service .> com.khronostier.model.enums.StatusService
com.khronostier.model.Service .> com.khronostier.model.Server
 
com.khronostier.controller.ServerController --> com.khronostier.service.ServerService : injeta
com.khronostier.service.ServerService --> com.khronostier.repository.ServerRepository : injeta
 
com.khronostier.controller.ServerController .> com.khronostier.dto.ServerRequestDTO : recebe
com.khronostier.service.ServerService .> com.khronostier.dto.ServerResponseDTO : retorna
com.khronostier.service.ServerService .> com.khronostier.model.Server : manipula

@enduml
