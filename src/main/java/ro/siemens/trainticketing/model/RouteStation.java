package ro.siemens.trainticketing.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RouteStation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int stationOrder;

    @ManyToOne(optional = false)
    private Route route;

    @ManyToOne(optional = false)
    private Station station;
}