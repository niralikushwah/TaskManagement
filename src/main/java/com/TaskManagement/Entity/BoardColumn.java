package com.TaskManagement.Entity;

import com.TaskManagement.Enum.IssueStatus;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="board_columns",indexes= {@Index(columnList="board_id,position")})

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BoardColumn
{
  @Id
  @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;
  
  @ManyToOne(fetch=FetchType.LAZY)
  @JoinColumn(name="board_id")
  private Board board;
  
  private String name;
  public Long getId() {
	return id;
}
  public void setId(Long id) {
	this.id = id;
  }
  public Board getBoard() {
	return board;
  }
  public void setBoard(Board board) {
	this.board = board;
  }
  public String getName() {
	return name;
  }
  public void setName(String name) {
	this.name = name;
  }
  public IssueStatus getStatusKey() {
	return statusKey;
  }
  public void setStatusKey(IssueStatus statusKey) {
	this.statusKey = statusKey;
  }
  public Integer getPosiiton() {
	return position;
  }
  public void setPosiiton(Integer posiiton) {
	this.position = posiiton;
  }
  public Integer getWipLimit() {
	return wipLimit;
  }
  public void setWipLimit(Integer wipLimit) {
	this.wipLimit = wipLimit;
  }
  private IssueStatus statusKey;
  private Integer position;
  private Integer wipLimit;
}

