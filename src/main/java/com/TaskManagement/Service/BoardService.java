package com.TaskManagement.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.TaskManagement.Entity.Board;
import com.TaskManagement.Entity.BoardCard;
import com.TaskManagement.Entity.BoardColumn;
import com.TaskManagement.Entity.Issue;
import com.TaskManagement.Repository.BoardCardRepository;
import com.TaskManagement.Repository.BoardColumnRepository;
import com.TaskManagement.Repository.BoardRepository;
import com.TaskManagement.Repository.IssueRepository;



@Service
public class BoardService {
   @Autowired
   private BoardRepository boardRepo;
   
   @Autowired
   private BoardColumnRepository boardColumnRepo;
   
   @Autowired
   private BoardCardRepository boardCardRepo;
   
   @Autowired
   private IssueRepository issueRepo;
   
   public Board createBoard(Board board)
   {
	   return boardRepo.save(board);
	 
   }
   
   public Optional<Board>getByBoardId(Long id)
   {
	   return boardRepo.findById(id);
   }
   
   public List<BoardColumn>getBoardColumns(Long boardId)
   {
	   return boardColumnRepo.findByBoardIdOrderByPosition(boardId);
   }
   
   public List<BoardCard>getBoardByCards(Long boardId,Long columnId)
   {
	   return boardCardRepo.findByBoardIdAndColumnIdOrderByPosition(boardId,columnId);
	   
   }
   
   public Optional<Board>findById(Long id)
   {
	   return boardRepo.findById(id);
   }
  
   @Transactional
   public BoardCard addIssueToBoard(Long boardId,Long columnId,Long issueId)
   {
	  Issue issue = issueRepo.findById(issueId).orElseThrow(()-> new RuntimeException("Issue not found"));
	  boardCardRepo.findByIssueId(issueId).ifPresent(boardCardRepo::delete);
	  
	  BoardColumn column = boardColumnRepo.findById(columnId).orElseThrow(()-> new RuntimeException("Column not found"));
	  
	  if(column.getWipLimit()!=null && column.getWipLimit()>0)
	  {
		  long count = boardCardRepo.countByBoardIdAndColumnId(boardId, columnId);
		  if(count >= column.getWipLimit())
		  {
			  throw new RuntimeException("Wip limit exceeded for column : "+column.getName());
			  
		  }
	  }
	  
	  List<BoardCard>existing= boardCardRepo.findByBoardIdAndColumnIdOrderByPosition(boardId,columnId);
	  int position = existing.size();
	  
	  BoardCard card = new BoardCard();
	  card.setBoardId(boardId);
	  card.setColumn(column);
	  card.setIssueId(issueId);
	  card.setPosition(position);
	 
	//  if(column.getStatusKey() != null)
	  //{
		//  issue.setIssueStatus(Enum.valueOf(com.TaskManagement.Enum.IssueStatus.class, column.getStatusKey()));
		  //issueRepo.save(issue);
		  
	  //}
	  return boardCardRepo.save(card);
   }
   
   @Transactional 
   public void moveCard(Long boardId,Long cardId, Long columnId,int position,String performnBy)
   {
	  BoardCard card = boardCardRepo.findById(cardId).orElseThrow(()-> new RuntimeException("card not found"));
	  BoardColumn from = card.getColumn();
	  BoardColumn to = boardColumnRepo.findById(columnId).orElseThrow(()-> new RuntimeException("column not found"));
	  
	  if(to.getWipLimit() != null && to.getWipLimit()>0)
     {
		long count = boardCardRepo.countByBoardIdAndColumnId(boardId,columnId);
		if(!Objects.equals(from.getId(),to.getId() )&& count>= to.getWipLimit())
		{
			throw new RuntimeException("Wip limit exceeded for column : "+to.getName());
		}
     }
	  
	  List<BoardCard>fromList=boardCardRepo.findByBoardIdAndColumnIdOrderByPosition(boardId,columnId);
	  for(BoardCard c:fromList)
	  {
		  if(c.getPosition() > card.getPosition())
		  {
			  c.setPosition(c.getPosition()-1);
			  boardCardRepo.save(c);
		  }
	  }
	  List<BoardCard>toList=boardCardRepo.findByBoardIdAndColumnIdOrderByPosition(boardId, to.getId());
	  for(BoardCard c:toList)
	  {
		  if(c.getPosition()>=card.getPosition())
		  {
			  c.setPosition(c.getPosition() + 1);
			  boardCardRepo.save(c);
		  }
	  }
	  card.setColumn(to);
	  card.setPosition(card.getPosition());
	  boardCardRepo.save(card);
	  
	  issueRepo.findById(card.getIssueId()).ifPresent(issue->
	  {
		  if(to.getStatusKey() !=null)
		  {
			  issue.setIssueStatus(to.getStatusKey());
			  issueRepo.save(issue);
		  }
	  });
 }
   @Transactional
   public void recordColumn(Long boardId,Long columnId,List<Long>orderedByCardIds)
   {
	   int position=0;
	   for(Long cid:orderedByCardIds)
	   {
		   BoardCard card=boardCardRepo.findById(cid).orElseThrow(()-> new RuntimeException("card not found"));
		   card.setPosition(position++);
		   boardCardRepo.save(card);
	   }
   }
   
   @Transactional
   public void startSprint(Long sprintId)
   {
	   
   }
   
   @Transactional
   public void completeSprint(Long sprintId)
   {
	   
   }
   
}
